export const DEFAULT_CONSTANTS = {
  "Brewers Barrel (BB)": 163.659157,
  "Hectolitre (hL)": 100.0,
  "Litre (L)": 1.0,
  "Millilitre (mL)": 0.001,
  "Gallon (imp)": 4.546087694444444,
  "Pint (imp)": 0.5682609618055555,
  "50L Keg": 50.0,
  "30L Keg": 30.0,
  "19.5L Keg": 19.5,
  "Case 24 x 330mL": 7.92,
  "Case 15 x 500mL": 7.5,
  "Case 12 x 330mL": 3.96,
  "Case 24 x 355mL": 8.52,
  "Case 24 x 250mL": 6.0
};
export const COMMON_TARGETS = [
  "Hectolitre (hL)","Litre (L)","Pint (imp)","Gallon (imp)",
  "Brewers Barrel (BB)","50L Keg","30L Keg","19.5L Keg",
  "Case 24 x 330mL","Case 15 x 500mL"
];
export function periodMultiplier(p) { return p==="Per Week -> Year"?52: p==="Per Month -> Year"?12:1; }
export function convert(a, s, t, {period="Standard (no yearly scaling)", constants=DEFAULT_CONSTANTS}={}) {
  if (a==null || isNaN(a)) return NaN;
  if (!constants[s] || !constants[t]) throw new Error("Unknown unit");
  const ls = +constants[s], lt = +constants[t]; return a * (ls/lt) * periodMultiplier(period);
}
export function quickConversions(a, s, p="Standard (no yearly scaling)", targets=COMMON_TARGETS, constants=DEFAULT_CONSTANTS) {
  return targets.map(t => ({ targetUnit: t, value: convert(a, s, t, { period: p, constants }) }));
}