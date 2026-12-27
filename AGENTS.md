# Table of Contents

1.  [Rules:](#org528a3c1)
2.  [Information:](#org528a3c1)


<a id="rules"></a>

# Rules:

1. AI must not implement new functionality. Its role is limited to assisting
   with existing code.
2. AI should primarily be used for porting the project to newer Minecraft
   versions, and generating boilerplate code, such as: renders of the mobs and
   jsons.
3. When porting code, AI must preserve all existing functionality and behavior.
   Only make changes necessary for compatibility with the target version.
4. AI must not refactor, optimize, or restructure existing code unless
   explicitly requested.
5. After porting Java code, AI must also port the associated JSON files to
   ensure compatibility with the target version.
6. AI must not remove existing functionality or make unrelated changes.
7. AI must follow the project's existing coding conventions and architecture.
8. When code is changed, AI must run `./gradlew build` to check if the
   code works.

<a id="information"></a>

# Information

All necessary code information is located in README.org
