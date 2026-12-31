# Interactive blocks inside the written lesson

Directive (Marcos, 30/12/2026): new lessons are more dynamic. Along the
written text — not only the 12 questions at the end — the student meets
small interactive elements about what was presented up to that point:
a quick question, a match-terms-with-meanings game, true/false.

## Data format (ready now; visual follows approved Stitch screens)

Each lesson may carry `interactive.json` next to `lesson.md`:

```json
{
  "schemaVersion": 1,
  "blocks": [
    {
      "id": "int-1",
      "type": "quick_question",
      "prompt": "Pergunta sobre o que acabou de ser apresentado?",
      "options": ["...", "...", "...", "..."],
      "answerIndex": 0,
      "explanation": "Por que a resposta certa é essa."
    },
    {
      "id": "int-2",
      "type": "match_terms",
      "prompt": "Combine cada termo com seu significado.",
      "pairs": [
        { "term": "Termo", "meaning": "Significado" }
      ]
    },
    {
      "id": "int-3",
      "type": "true_false",
      "prompt": "Verdadeiro ou falso?",
      "statements": [
        { "text": "Afirmação.", "isTrue": true, "explanation": "..." }
      ]
    }
  ]
}
```

Placement in the text: a line in `lesson.md` containing only the marker

```
[[interactive:int-1]]
```

marks where the block appears in the reading flow. Markers reference
`blocks[].id`. Old lessons have no `interactive.json` and no markers and
keep working unchanged. The app renders the blocks inline (approved by Marcos
30/12/2026, Stitch screens); a marker without a matching block is hidden,
never shown as raw text.

## Generation rules

- Every NEW lesson includes 3 interactive blocks spread along the text:
  1 quick_question after the first content sections, 1 match_terms in the
  middle, 1 true_false before Pontos-chave. Order may vary by subject.
- Content rule: a block may only use what the lesson already presented
  before its marker. No term/concept from later sections.
- quick_question: 4 options, plausible distractors, explanation.
- match_terms: 4-6 pairs, terms from the lesson, meanings in own words.
- true_false: 3-5 statements, mixed true/false, explanation each.
- LaTeX allowed in prompts/options/statements, same rules as lesson.md.
- `scripts/validate_lesson_quality.py` validates interactive.json when
  present: schema, ids unique, markers match blocks both ways, answer
  indexes in range, pair/statement counts. Lessons without the file pass
  (legacy), so the gate tightens only for new generation batches.
