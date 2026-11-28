SUBMISSION  BY: JHON CONCEPCION & DONNA UY

# Student Registration System

A Java console program for registering students, validating their information, and displaying registered records.

## Improvements

- Reject empty, whitespace-only and null names.
- Reject zero or negative ages.
- Accept only finite grades from 0 to 100, inclusive.
- Prevent duplicate names regardless of letter case or surrounding spaces.
- Store and display the name, age and grade together.
- Encapsulate student records and handle an empty registration list.
- Preserve the original demonstration inputs.

## Compile and run

Requires Java 8 or newer.

```sh
javac StudentRegistration.java StudentRegistrationTest.java
java StudentRegistration
java StudentRegistrationTest
```

## Verification

The main program compiled and executed successfully. All 20 automated checks passed in local testing, including invalid inputs, valid registrations, duplicate detection, grade boundaries and complete record display.

## Scope

This is an in-memory demonstration, not a persistent database. Duplicate detection uses names; a real registration system should use unique student IDs. The original assignment rubric was not available, so these changes address the issues identified in the original Java source.
