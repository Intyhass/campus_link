# CampusLink — BBIT 401
Source reconstruction from the 14 course guides. Not compiled or device-tested. The docs folder retains the extracted weekly guides and code snippets for reference. Android: open android/ in Android Studio, sync Gradle using JDK 17 and SDK 35, run on emulator. No Gradle wrapper is bundled; use IDE Gradle support or installed Gradle 8.9 to generate it. iOS: create an Objective-C UIKit app in Xcode, remove storyboard as in week 10, copy the source files from ios/CampusLink (CLTaskTests.m belongs in a unit test target), configure SceneDelegate in the scene manifest. No Xcode project is bundled. Signing credentials are intentionally excluded; follow week 9 for release signing. No weekly Git history or tags are claimed.

To push to your empty repository:
```sh
git init
git add .
git commit -m "Reconstruct CampusLink course project"
git branch -M main
git remote add origin https://github.com/Intyhass/campus_link.git
git push -u origin main
```
