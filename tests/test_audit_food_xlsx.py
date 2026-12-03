from __future__ import annotations

import tempfile
import unittest
from pathlib import Path

from openpyxl import Workbook

from audit_food_xlsx import audit


class AuditFoodXlsxTests(unittest.TestCase):
    def test_reports_sheets_dimensions_and_blank_cells(self) -> None:
        with tempfile.TemporaryDirectory() as directory:
            path = Path(directory) / "sample.xlsx"
            workbook = Workbook()
            sheet = workbook.active
            sheet.title = "Foods"
            sheet.append(["Food", "Protein (g)", "Fat (g)"])
            sheet.append(["Rice", 2.7, None])
            sheet.append(["Lentil", 9.0, 0.4])
            workbook.create_sheet("Notes")
            workbook.save(path)
            workbook.close()

            report = audit(path)
            self.assertEqual(report["sheet_count"], 2)
            foods = report["sheets"][0]
            self.assertEqual(foods["title"], "Foods")
            self.assertEqual(foods["max_row"], 3)
            self.assertEqual(foods["max_column"], 3)
            self.assertEqual(foods["non_empty_by_column"]["C"], 2)
            self.assertEqual(foods["rows_with_values"], 3)

    def test_counts_formulas_without_recalculating(self) -> None:
        with tempfile.TemporaryDirectory() as directory:
            path = Path(directory) / "formula.xlsx"
            workbook = Workbook()
            sheet = workbook.active
            sheet.append(["A", "B"])
            sheet.append([2, "=A2*3"])
            workbook.save(path)
            workbook.close()

            report = audit(path)
            self.assertEqual(report["sheets"][0]["formula_count"], 1)

    def test_rejects_non_xlsx_file(self) -> None:
        with tempfile.TemporaryDirectory() as directory:
            path = Path(directory) / "bad.xlsx"
            path.write_text("not an xlsx", encoding="utf-8")
            with self.assertRaises(ValueError):
                audit(path)


if __name__ == "__main__":
    unittest.main()
