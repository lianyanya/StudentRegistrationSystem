# Code Review Findings

## Parts B and C - Review of the Existing Code

- Reviewed file: `StudentRegistration.java`
- Original commit: [`2adb6a7`](https://github.com/lianyanya/StudentRegistrationSystem/commit/2adb6a7e25b511701c4a16b97deae5e67b1dd892)
- Review scope: the original source code provided in Part B.

These findings are documented retrospectively because a correction commit was made prematurely. The original program should be restored before the developer submits a new set of corrections for review.

| No. | Category | Finding | Suggested correction |
| --- | --- | --- | --- |
| 1 | Naming conventions | Parameters `n`, `a`, and `g` do not explain their purpose. | Rename them to `name`, `age`, and `grade`. |
| 2 | Naming conventions | The methods `add` and `display` have very general names. | Use descriptive names such as `addStudent` and `displayStudents`. |
| 3 | Naming conventions | The loop variable `s` does not describe the value it holds. | Use `student` or `studentName`. |
| 4 | Code formatting | Excessive blank lines interrupt short methods. | Apply consistent spacing and formatting. |
| 5 | Input validation | Empty and whitespace-only names are accepted. | Reject names that are blank after trimming. |
| 6 | Input validation | Null names are accepted and stored. | Check for null before processing the name. |
| 7 | Input validation | Negative and zero ages are accepted. | Require a positive age. |
| 8 | Input validation | Grades outside the assumed 0–100 scale are accepted, including 150 in the sample. | Validate against the agreed grading scale. |
| 9 | Input validation | NaN and infinite grades are accepted. | Reject non-finite double values. |
| 10 | Logical error | John is registered twice without a duplicate check. | Define student identity and check for duplicates before insertion. |
| 11 | Logical error | Only names are stored; age and grade are lost after registration. | Store the three fields together in a Student class. |
| 12 | Logical error | The success message is printed even for invalid or duplicate records. | Print success only after valid registration. |
| 13 | Security / encapsulation | The mutable student list is accessible to other classes in the package, bypassing any registration rules. | Make the list private and control access through methods. |
| 14 | Maintainability | Registration, record storage, and console printing are combined. | Separate responsibilities where practical. |
| 15 | Maintainability | The `void` return type gives callers no programmatic indication of success or failure. | Return a boolean or another documented result. |
| 16 | Usability | Displaying an empty list gives no feedback. | Print a message when no students have been registered. |

### Additional review observations

- Exception handling: the current hard-coded program does not parse external input, so there is no demonstrated parsing exception to catch. Explicit validation is more appropriate here than a broad try-catch. If interactive input is added, handle invalid numeric input at that boundary.
- Duplicate code: there is no substantial repeated implementation in the original source. The two identical John calls are useful as a duplicate-registration example, not a reason to remove the demonstration. A shared record formatter could help avoid repeated output code when full student records are introduced.
- Grade range and duplicate identity are assumptions to confirm with the group. Name-only duplicate detection may reject different students with the same name.

## Part E - Technical review checklist

To be applied to the developer's actual pull request:

- [ ] Examine the Files changed tab.
- [ ] Check whether the documented original problems were corrected.
- [ ] Leave inline comments on problematic changed lines.
- [ ] Identify any new issues introduced by the modifications.
- [ ] Check that a valid student can still be registered and displayed, invalid records are rejected, duplicates are handled, and complete student details are retained.
- [ ] Submit the appropriate review outcome (approve or request changes).

## Initial conclusion

Corrections are recommended. The original source accepts invalid data and duplicate records and does not retain complete student information. The developer should submit proposed changes through a pull request for technical review.

This document records the initial source review, not a submitted pull request review or completed regression test. Part E must be performed on the actual developer pull request.
