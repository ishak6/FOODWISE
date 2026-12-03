# FOODWISE UI Reference Inventory & Comparison Gate

**Purpose:** keep the approved visual references traceable and prevent a design mockup from being mistaken for a running app screen.

## Reference inventory in main
| Reference | File | Intended screen |
|---|---|---|
| Home dashboard | docs/ui-final/home-dashboard.svg | Personal Food Dashboard |
| Recipe library | docs/ui-final/recipe-library.svg | Recipe Book Library / Recipe Engine |
| Meal planner | docs/ui-final/meal-planner.svg | Smart Meal Planner |
| Nutrition dashboard | docs/ui-final/nutrition-dashboard.svg | Complete Nutrition Intelligence |
| Grocery manager | docs/ui-final/grocery-manager.svg | Smart Grocery Manager |
| AI assistant | docs/ui-final/ai-assistant.svg | Offline/Online AI entry point |
| Additional visual reference | docs/ui-final/file_00000000e0d081faa243978495e141ad.png | Original supplied visual reference; inspect at full resolution before implementation |

## Visual baseline to preserve
- iOS-inspired, premium, restrained visual language.
- Forest-green primary surfaces/actions with warm cream/white surfaces; dark theme uses deep forest/charcoal with readable contrast.
- Rounded cards, consistent spacing, clean typography, minimal line icons and intentional food imagery.
- Responsive Android phone layouts; no clipping, overflow, overlapping controls or tiny tap targets.
- Light, dark and system theme.
- Bengali and English text must both fit without truncation or broken glyph shaping.

## Required screenshot comparison protocol (after each UI milestone)
1. Capture the actual running Android screen at the target device resolution and density.
2. Capture the corresponding reference at the same aspect ratio/crop.
3. Compare hierarchy, spacing, alignment, typography, colors, card geometry, icon weight, image crop, navigation and visible content.
4. Check states: loading, empty, populated, error, disabled, selected, validation and dark theme.
5. Exercise every visible control and verify the resulting navigation/data mutation.
6. Record screenshot paths, device/API, build SHA, screen name, comparison notes and pass/fail.
7. Fix mismatches and recapture; never mark UI complete from SVG inspection alone.

## Current verified state
- Six SVG design comps and one PNG visual reference exist in the repository.
- There is no Android app source, no APK, no runtime screenshot and no actual UI comparison yet.
- These files are design references only, not evidence that the app has been implemented.
- Do not create substitute or invented screenshots. Runtime evidence must come from a real build running on an emulator/device.

## UI acceptance matrix
| Screen | Reference present | Runtime implementation | Runtime screenshot | Functional interaction test |
|---|---:|---:|---:|---:|
| Home dashboard | Yes | Not started | Not available | Not run |
| Recipe library | Yes | Not started | Not available | Not run |
| Meal planner | Yes | Not started | Not available | Not run |
| Nutrition dashboard | Yes | Not started | Not available | Not run |
| Grocery manager | Yes | Not started | Not available | Not run |
| AI assistant | Yes | Not started | Not available | Not run |
| Pantry, food safety, image intelligence, budget, recipe studio, waste reduction, sync, settings | No dedicated reference identified in current inventory | Not started | Not available | Not run |
