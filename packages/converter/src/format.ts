export function formatNumberSmart(rawValue: number | null | undefined): string {
  const value = Number.isFinite(rawValue as number) ? (rawValue as number) : 0;
  const abs = Math.abs(value);
  let maxDecimals = 2;

  if (abs >= 1000) {
    maxDecimals = 2;
  } else if (abs >= 100) {
    maxDecimals = 2;
  } else if (abs >= 1) {
    maxDecimals = 3;
  } else if (abs >= 0.01) {
    maxDecimals = 4;
  } else if (abs >= 0.0001) {
    maxDecimals = 6;
  } else {
    maxDecimals = 8;
  }

  const fixed = abs.toFixed(maxDecimals);
  const trimmed = fixed.replace(/\.?0+$/, "");
  const [intPart, fracPart] = trimmed.split(".");
  const groupedInt = intPart.replace(/\B(?=(\d{3})+(?!\d))/g, ",");
  const sign = value < 0 ? "-" : "";

  return fracPart ? `${sign}${groupedInt}.${fracPart}` : `${sign}${groupedInt}`;
}
