import json
import tempfile
import unittest
from pathlib import Path

from validate_recipe_provenance import validate


class RecipeProvenanceTests(unittest.TestCase):
    def setUp(self):
        self.record = json.loads(Path("data/recipe-source-fixtures/fannie-farmer-1910-baked-custard.json").read_text(encoding="utf-8"))

    def test_accepts_attributed_test_fixture(self):
        self.assertEqual(validate(self.record), [])

    def test_rejects_missing_page_locator(self):
        record = json.loads(json.dumps(self.record))
        record["recipe"]["page_start"] = None
        self.assertTrue(any("page_start" in error for error in validate(record)))

    def test_rejects_unapproved_text_license(self):
        record = json.loads(json.dumps(self.record))
        record["rights"]["text_license_status"] = "unknown"
        self.assertTrue(any("text_license_status" in error for error in validate(record)))

    def test_requires_separate_image_rights(self):
        record = json.loads(json.dumps(self.record))
        record["assets"]["image_included"] = True
        self.assertTrue(any("images require separate" in error for error in validate(record)))

    def test_requires_share_alike_and_attribution(self):
        record = json.loads(json.dumps(self.record))
        record["rights"]["share_alike"] = False
        self.assertTrue(any("share_alike" in error for error in validate(record)))
        record["rights"]["share_alike"] = True
        record["rights"]["attribution"] = ""
        self.assertTrue(any("attribution" in error for error in validate(record)))


if __name__ == "__main__":
    unittest.main()
