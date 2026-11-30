# Killer Ink

Hard killer sudoku for Android, where every puzzle can be solved by pure logic, with no guessing.

Killer Ink is a fork of [LibreSudoku](https://github.com/kaajjo/LibreSudoku) by kaajjo. It keeps
LibreSudoku's GPL-3.0 license and builds on its app. This fork focuses on killer sudoku:

- Puzzles are generated on the phone and checked by a step-by-step logical solver, so each one
  has a single solution you can reach without trial and error.
- Levels from Easy to Extreme come from the techniques a puzzle needs. Extreme puzzles have no
  one-cell cages, so no digit is given.
- Hints are off by default.
- No ads, no account, no tracking. Games and statistics stay on your phone
  ([privacy policy](PRIVACY.md)).

Questions and bug reports: [issues](https://github.com/Ephpotle/LibreSudoku/issues).

---

The rest of this page is LibreSudoku's original README, kept for credit and reference.

![LibreSudoku Banner](https://github.com/kaajjo/Libre-Sudoku/assets/87094439/20b710de-4074-4e2e-8b94-04b55507874f")
Open Source sudoku application designed to be as user friendly and customizable as possible \
Built with [Jetpack Compose](https://developer.android.com/jetpack/compose) and [Material3](https://m3.material.io/)


## 📱 Screenshots 
<div>
  <img src="fastlane/metadata/android/en-US/images/phoneScreenshots/1.jpg" width="25%" />
  <img src="fastlane/metadata/android/en-US/images/phoneScreenshots/2.jpg" width="25%" />
  <img src="fastlane/metadata/android/en-US/images/phoneScreenshots/3.jpg" width="25%" />
  <img src="fastlane/metadata/android/en-US/images/phoneScreenshots/4.jpg" width="25%" />
  <img src="fastlane/metadata/android/en-US/images/phoneScreenshots/5.jpg" width="25%" />
  <img src="fastlane/metadata/android/en-US/images/phoneScreenshots/6.jpg" width="25%" />
</div>

## 💡 Features
- 6x6, 9x9, and 12x12 sudoku boards with 4 difficulty levels
- Countless customization options
- Advanced statistics and game history - previous games list, best and average times for each mode, win streak and percentage
- Saves. You can continue any unfinished game and start a new one whenever you want
- Tutorials for playing techniques
- Create your own sudoku puzzles!
- Import custom sudoku files

## Updates
Install updates through your app store or download a new release from GitHub.
The app does not check for updates, download APKs, or request internet access.

## Future plans
- Better hint system (explain the next move instead of just revealing the value)
- Complete set of sudoku technique tutorials
- Custom sudoku from gallery or camera picture
- More customization options (customize anything that can be customized🔥)

## Generator and logical rating

The classic generator uses DLX uniqueness checks and a versioned logical rating policy.

## 🌍 Translation
You can help to translate LibreSudoku into your language at [Hosted Weblate](https://hosted.weblate.org/engage/libresudoku/)\
[![Translation status](https://hosted.weblate.org/widgets/libresudoku/-/multi-auto.svg)](https://hosted.weblate.org/engage/libresudoku/)

## Credits
This project uses a modified version of [QQWing](https://github.com/stephenostermiller/qqwing) - sudoku puzzle generator and solver\

† [Tachiyomi](https://github.com/tachiyomiorg/tachiyomi)

[Seal](https://github.com/JunkFood02/Seal)

[Open Sudoku](https://gitlab.com/opensudoku/opensudoku)

[Privacy Friendly Sudoku](https://github.com/SecUSo/privacy-friendly-sudoku)

## License
[![](https://img.shields.io/github/license/kaajjo/libre-sudoku)](https://github.com/kaajjo/libre-sudoku/blob/main/LICENSE)
