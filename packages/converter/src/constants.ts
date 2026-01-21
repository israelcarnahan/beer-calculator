export const UNIT_LITRES: Record<string, number> = {
  "Brewers Barrel (BB)": 163.659157,
  "Hectolitre (hL)": 100,
  "Litre (L)": 1,
  "Millilitre (mL)": 0.001,
  "Gallon (imp)": 4.546087694444444,
  "Pint (imp)": 0.5682609618055555,
  "50L Keg": 50,
  "30L Keg": 30,
  "19.5L Keg": 19.5,
  "Case 24 x 330mL": 7.92,
  "Case 15 x 500mL": 7.5,
  "Case 12 x 330mL": 3.96,
  "Case 24 x 355mL": 8.52,
  "Case 24 x 250mL": 6
};

export const PINNED_UNIT_ORDER = [
  "Brewers Barrel (BB)",
  "Hectolitre (hL)",
  "Gallon (imp)",
  "Litre (L)",
  "50L Keg",
  "30L Keg",
  "19.5L Keg",
  "Pint (imp)",
  "Case 24 x 330mL",
  "Case 15 x 500mL"
] as const;

export const UNIT_ORDER = [
  ...PINNED_UNIT_ORDER,
  "Millilitre (mL)",
  "Case 12 x 330mL",
  "Case 24 x 355mL",
  "Case 24 x 250mL"
] as const;

export type Unit = keyof typeof UNIT_LITRES;
