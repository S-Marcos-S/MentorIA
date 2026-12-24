#!/usr/bin/env python3
"""
Renders crisp, high-contrast mathematical, physics, or chemistry formulas and
clean summary cards as PNG images using matplotlib mathtext (zero AI typos).
"""

from __future__ import annotations

import argparse
from pathlib import Path

import matplotlib
matplotlib.use("Agg")
import matplotlib.pyplot as plt


def render_formula_card(
    title: StringLike,
    formulas: list[str],
    subtitle: str,
    output_path: Path,
) -> None:
    fig_height = max(2.6, 1.3 + 0.72 * len(formulas))
    fig, ax = plt.subplots(figsize=(8.0, fig_height), dpi=200)
    fig.patch.set_facecolor("#0A0A0C")
    ax.set_facecolor("#0A0A0C")
    ax.axis("off")

    # Subtle indigo top bar
    ax.plot([0.04, 0.96], [0.92, 0.92], color="#5C7CFA", linewidth=2.5, transform=ax.transAxes)
    ax.text(
        0.04, 0.85, str(title),
        color="#5C7CFA", fontsize=13, fontweight="bold",
        ha="left", va="top", transform=ax.transAxes, family="DejaVu Sans",
    )

    step = 0.62 / max(1, len(formulas))
    for i, formula in enumerate(formulas):
        y = 0.70 - i * step
        ax.text(
            0.50, y, formula,
            color="#F5F5F7", fontsize=16,
            ha="center", va="center", transform=ax.transAxes,
        )

    if subtitle:
        ax.text(
            0.50, 0.08, subtitle,
            color="#9A9AA6", fontsize=10.5,
            ha="center", va="bottom", transform=ax.transAxes, family="DejaVu Sans",
        )

    output_path.parent.mkdir(parents=True, exist_ok=True)
    plt.savefig(output_path, dpi=200, bbox_inches="tight", pad_inches=0.22, facecolor=fig.get_facecolor())
    plt.close(fig)


StringLike = str


def main() -> int:
    parser = argparse.ArgumentParser(description="Render crisp formula card PNG.")
    parser.add_argument("--title", required=True)
    parser.add_argument("--formula", action="append", required=True, help="Matplotlib mathtext string (repeatable).")
    parser.add_argument("--subtitle", default="")
    parser.add_argument("--out", required=True)
    args = parser.parse_args()

    render_formula_card(args.title, args.formula, args.subtitle, Path(args.out))
    print(f"Rendered {args.out}")
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
