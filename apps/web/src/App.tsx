import { useMemo, useState } from "react";
import {
  UNIT_ORDER,
  convert,
  formatNumberSmart,
  getAllConversions,
  type Period,
  type Unit
} from "@beer-calculator/converter";
import "./App.css";

const PERIOD_OPTIONS: Period[] = ["Standard", "Weekly -> Year", "Monthly -> Year"];

function parseAmount(input: string) {
  const value = Number.parseFloat(input);
  return Number.isFinite(value) && value >= 0 ? value : 0;
}

function App() {
  const [period, setPeriod] = useState<Period>("Standard");
  const [amountInput, setAmountInput] = useState("0");
  const [sourceUnit, setSourceUnit] = useState<Unit>("50L Keg");
  const [targetUnit, setTargetUnit] = useState<Unit>("Brewers Barrel (BB)");
  const [isExpanded, setIsExpanded] = useState(true);

  const amount = parseAmount(amountInput);

  const primaryValue = useMemo(
    () => convert(amount, sourceUnit, targetUnit, period),
    [amount, sourceUnit, targetUnit, period]
  );

  const conversions = useMemo(
    () => getAllConversions(amount, sourceUnit, period),
    [amount, sourceUnit, period]
  );

  return (
    <div className="app">
      <header className="app-header">
        <div className="display">
          <div className="display-value">{formatNumberSmart(primaryValue)}</div>
          <div className="display-unit">{targetUnit}</div>
        </div>
      </header>

      <section className="controls">
        <label className="control">
          <span className="control-label">Period</span>
          <select
            value={period}
            onChange={(event) => setPeriod(event.target.value as Period)}
          >
            {PERIOD_OPTIONS.map((option) => (
              <option key={option} value={option}>
                {option}
              </option>
            ))}
          </select>
        </label>

        <label className="control">
          <span className="control-label">Amount</span>
          <input
            inputMode="decimal"
            type="number"
            min="0"
            step="any"
            value={amountInput}
            onChange={(event) => setAmountInput(event.target.value)}
            onBlur={() => {
              if (!amountInput) {
                setAmountInput("0");
              }
            }}
          />
        </label>

        <label className="control">
          <span className="control-label">Source Unit</span>
          <select
            value={sourceUnit}
            onChange={(event) => setSourceUnit(event.target.value as Unit)}
          >
            {UNIT_ORDER.map((unit) => (
              <option key={unit} value={unit}>
                {unit}
              </option>
            ))}
          </select>
        </label>

        <label className="control">
          <span className="control-label">Target Unit</span>
          <select
            value={targetUnit}
            onChange={(event) => setTargetUnit(event.target.value as Unit)}
          >
            {UNIT_ORDER.map((unit) => (
              <option key={unit} value={unit}>
                {unit}
              </option>
            ))}
          </select>
        </label>
      </section>

      <section className="secondary">
        <button
          className="toggle"
          type="button"
          onClick={() => setIsExpanded((prev) => !prev)}
          aria-expanded={isExpanded}
        >
          <span>All Conversions</span>
          <span className={`caret ${isExpanded ? "open" : ""}`} aria-hidden="true">
            ▾
          </span>
        </button>

        {isExpanded && (
          <div className="conversion-list" role="list">
            {conversions.map((item) => (
              <div
                key={item.unit}
                role="listitem"
                className={`unit-row ${item.unit === targetUnit ? "is-target" : ""}`}
              >
                <div className="unit-name">{item.unit}</div>
                <div className="unit-value">{formatNumberSmart(item.value)}</div>
              </div>
            ))}
          </div>
        )}
      </section>
    </div>
  );
}

export default App;
