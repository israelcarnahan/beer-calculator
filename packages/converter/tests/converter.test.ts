import { describe, it, expect } from "vitest";
import {
  convert,
  formatNumberSmart,
  periodMultiplier,
  UNIT_LITRES
} from "../src/index";

describe("periodMultiplier", () => {
  it("returns expected multipliers", () => {
    expect(periodMultiplier("Standard")).toBe(1);
    expect(periodMultiplier("Weekly -> Year")).toBe(52);
    expect(periodMultiplier("Monthly -> Year")).toBe(12);
  });
});

describe("convert", () => {
  it("converts litres to hectolitres", () => {
    expect(convert(100, "Litre (L)", "Hectolitre (hL)", "Standard")).toBeCloseTo(1, 10);
  });

  it("converts keg 50L to litres", () => {
    expect(convert(1, "50L Keg", "Litre (L)", "Standard")).toBeCloseTo(50, 10);
  });

  it("converts brewers barrel to litres", () => {
    expect(convert(1, "Brewers Barrel (BB)", "Litre (L)", "Standard")).toBeCloseTo(
      UNIT_LITRES["Brewers Barrel (BB)"],
      10
    );
  });

  it("applies weekly period scaling", () => {
    const value = convert(5, "50L Keg", "Brewers Barrel (BB)", "Weekly -> Year");
    const expected = (5 * 50 * 52) / UNIT_LITRES["Brewers Barrel (BB)"];
    expect(value).toBeCloseTo(expected, 10);
  });
});

describe("formatNumberSmart", () => {
  it("formats large values with two decimals and separators", () => {
    expect(formatNumberSmart(12345.678)).toBe("12,345.68");
  });

  it("formats small values with expanded decimals", () => {
    expect(formatNumberSmart(0.005)).toBe("0.005");
    expect(formatNumberSmart(0.0000345)).toBe("0.0000345");
  });

  it("returns zero for invalid input", () => {
    expect(formatNumberSmart(Number.NaN)).toBe("0");
  });
});
