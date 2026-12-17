**Recovery Notes**

The original Android Studio project was lost when the memory of my father's computer was wiped. The compiled APK was still installed on my tablet, so I used JADX to recover the application-specific classes and resources.

**What was recovered**
- Application classes under `app/src/main/java/`
- Android resources under `app/src/main/res/`
- Android manifest

**Limitations** <br>
This is a source-inspection file, not a verified build. The original Kotlin source, complete Android Studio project, root Gradle configuration, and exact dependency versions were not recovered. Decompiled files may contain reconstruction artefacts.

