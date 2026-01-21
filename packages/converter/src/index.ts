import { UNIT_LITRES, UNIT_ORDER, type Unit } from "./constants";
import { formatNumberSmart } from "./format";

export type Period = "Standard" | "Weekly -> Year" | "Monthly -> Year";

export function periodMultiplier(period: Period): number {
  if (period === "Weekly -> Year") return 52;
  if (period === "Monthly -> Year") return 12;
  return 1;
}

export function convert(
  amount: number,
  sourceUnit: Unit,
  targetUnit: Unit,
  period: Period = "Standard",
  constants: Record<string, number> = UNIT_LITRES
): number {
  if (!Number.isFinite(amount)) return 0;
  const sourceLitres = constants[sourceUnit];
  const targetLitres = constants[targetUnit];
  if (!sourceLitres || !targetLitres) {
    throw new Error("Unknown unit");
  }
  return amount * (sourceLitres / targetLitres) * periodMultiplier(period);
}

export function getAllConversions(
  amount: number,
  sourceUnit: Unit,
  period: Period = "Standard",
  order: readonly Unit[] = UNIT_ORDER,
  constants: Record<string, number> = UNIT_LITRES
) {
  return order.map((targetUnit) => ({
    unit: targetUnit,
    value: convert(amount, sourceUnit, targetUnit, period, constants)
  }));
}

export { UNIT_LITRES, UNIT_ORDER, type Unit, formatNumberSmart };
