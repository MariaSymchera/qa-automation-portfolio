"use strict";

// Independent illustration. Amounts are integer cents; rates are basis points.
// Example: 800 basis points = 8%. No live accounting or jurisdictional rules.
function calculateInvoice({
  serviceFeeCents, laborCents, partsCents, depositCents,
  partsTaxBasisPoints = 800, technicianLaborShareBasisPoints = 5000
}) {
  const amounts = [serviceFeeCents, laborCents, partsCents, depositCents];
  const rates = [partsTaxBasisPoints, technicianLaborShareBasisPoints];
  if (!amounts.every(n => Number.isSafeInteger(n) && n >= 0)
      || !rates.every(n => Number.isSafeInteger(n) && n >= 0 && n <= 10000)) {
    throw new RangeError("Use nonnegative safe integer cents and rates from 0 to 10000");
  }
  // BigInt intermediates avoid floating-point rounding in monetary arithmetic.
  const roundRate = (cents, basisPoints) =>
    (BigInt(cents) * BigInt(basisPoints) + 5000n) / 10000n;
  const safeNumber = value => {
    if (value > BigInt(Number.MAX_SAFE_INTEGER)) throw new RangeError("Amount exceeds safe range");
    return Number(value);
  };
  const partsTax = roundRate(partsCents, partsTaxBasisPoints);
  const total = BigInt(serviceFeeCents) + BigInt(laborCents) + BigInt(partsCents) + partsTax;
  const remaining = total - BigInt(depositCents);
  return {
    partsTaxCents: safeNumber(partsTax),
    totalCents: safeNumber(total),
    amountDueCents: safeNumber(remaining > 0n ? remaining : 0n),
    customerCreditCents: safeNumber(remaining < 0n ? -remaining : 0n),
    technicianEarnedCents: safeNumber(roundRate(laborCents, technicianLaborShareBasisPoints))
  };
}

// Synthetic input: fee $70, labor $200, parts $100, deposit $150.
// Output: tax $8, total $378, amount due $228, technician earned $100.
// Whether earnings are payable depends on a separate reconciliation policy.
