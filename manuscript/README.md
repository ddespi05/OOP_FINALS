# Manuscript (LaTeX / Overleaf)

Technical manuscript for ITMC212, describing the `v2-refactor/` system.

## Use in Overleaf
1. Zip this `manuscript/` folder (so that `main.tex` is at the top of the zip).
2. Overleaf -> **New Project -> Upload Project** -> select the zip. Compiler: pdfLaTeX (default).
3. Open `main.tex` and press **Recompile**.

## Files
- `main.tex` - title page, packages, and `\input` of every section
- `sections/01_assessment.tex` ... `04_evaluation.tex` - the four required sections
- `sections/appendix_a_ai_disclosure.tex`, `appendix_b_repo_guide.tex` - the required appendices
- `figures/usecase.tex`, `classdiagram.tex`, `packages.tex` - UML diagrams drawn in TikZ (no image files)

## Using the DCS Manuscript template
The spec requires the DCS template. Import the template ZIP into Overleaf, then copy `sections/` and `figures/` into it,
`\input` the section files from its main file, and rename `\section` to `\chapter` if the template is chapter-based.
Add the packages listed at the top of `main.tex` (tikz libraries, listings, tabularx, booktabs, pdflscape, hyphenat) to the template preamble.

## Search for `GROUP TO COMPLETE`
Red bold text marks things only the group can fill in (repository link, what members actually did, how AI output was verified).
