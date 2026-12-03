import csv
import tempfile
import unittest
from pathlib import Path

from audit_food_dataset import audit, parse_number


class FoodDatasetAuditTests(unittest.TestCase):
    def test_reports_shape_missing_values_and_bengali_unicode(self):
        with tempfile.TemporaryDirectory() as tmp:
            path = Path(tmp) / "sample.csv"
            with path.open("w", encoding="utf-8", newline="") as f:
                writer = csv.DictWriter(f, fieldnames=["English Name", "Bengali Name", "Protein (g)", "Source Citation"])
                writer.writeheader()
                writer.writerow({"English Name": "Rice, raw", "Bengali Name": "চাল", "Protein (g)": "7.1", "Source Citation": "FCTB"})
                writer.writerow({"English Name": "Lentil, raw", "Bengali Name": "মসুর ডাল", "Protein (g)": "", "Source Citation": "IFCT"})
            result = audit(path)
            self.assertEqual(result["rows"], 2)
            self.assertEqual(result["columns"], 4)
            self.assertEqual(result["missing_by_column"]["Protein (g)"], 1)
            self.assertEqual(result["name_quality"]["bengali_unicode_rows"], 2)
            self.assertEqual(result["provenance_columns_detected"], ["Source Citation"])
            self.assertFalse(result["shape_matches_description"])

    def test_flags_duplicate_names_and_negative_numeric_candidates(self):
        with tempfile.TemporaryDirectory() as tmp:
            path = Path(tmp) / "sample.csv"
            with path.open("w", encoding="utf-8", newline="") as f:
                writer = csv.DictWriter(f, fieldnames=["English Name", "Bengali Name", "Iron mg", "Source"])
                writer.writeheader()
                writer.writerow({"English Name": "Rice", "Bengali Name": "ভাত", "Iron mg": "-1", "Source": "A"})
                writer.writerow({"English Name": " rice ", "Bengali Name": "ভাত", "Iron mg": "2", "Source": "B"})
            result = audit(path)
            self.assertEqual(result["name_quality"]["duplicate_english_normalized_values"], 1)
            self.assertEqual(result["name_quality"]["duplicate_bengali_values"], 1)
            self.assertEqual(result["suspicious_negative_values"]["Iron mg"], 1)

    def test_flags_malformed_rows_and_does_not_strip_ambiguous_commas(self):
        with tempfile.TemporaryDirectory() as tmp:
            path = Path(tmp) / "malformed.csv"
            path.write_text(
                "English Name,Bengali Name,Protein (g),Source\n"
                "Rice,চাল,7.2,FCTB\n"
                "Lentil,মসুর ডাল,8\n"
                "Fish,মাছ,6.5,USDA,unexpected\n",
                encoding="utf-8",
            )
            result = audit(path)
            self.assertEqual(len(result["malformed_rows"]), 2)
            self.assertEqual(result["malformed_rows"][0]["missing_header_cells"], ["Source"])
            self.assertEqual(result["malformed_rows"][1]["extra_field_count"], 1)
            self.assertIsNone(parse_number("1,2"))


    def test_counts_reported_zero_values_separately_from_missing(self):
        with tempfile.TemporaryDirectory() as tmp:
            path = Path(tmp) / "zeros.csv"
            with path.open("w", encoding="utf-8", newline="") as f:
                writer = csv.DictWriter(f, fieldnames=["English Name", "Bengali Name", "Protein (g)", "Source"])
                writer.writeheader()
                writer.writerow({"English Name": "Rice", "Bengali Name": "চাল", "Protein (g)": "0", "Source": "A"})
                writer.writerow({"English Name": "Lentil", "Bengali Name": "মসুর", "Protein (g)": "", "Source": "B"})
            result = audit(path)
            self.assertEqual(result["numeric_field_stats_candidate_only"]["Protein (g)"]["zero_count"], 1)
            self.assertEqual(result["missing_by_column"]["Protein (g)"], 1)

    def test_missing_file_is_rejected(self):
        with tempfile.TemporaryDirectory() as tmp:
            with self.assertRaises(FileNotFoundError):
                audit(Path(tmp) / "missing.csv")

    def test_empty_file_has_explicit_schema_issues(self):
        with tempfile.TemporaryDirectory() as tmp:
            path = Path(tmp) / "empty.csv"
            path.write_text("", encoding="utf-8")
            result = audit(path)
            self.assertEqual(result["rows"], 0)
            self.assertEqual(result["columns"], 0)
            self.assertIn("Could not identify an English food-name column.", result["issues_requiring_human_review"])


if __name__ == "__main__":
    unittest.main()
