import Decimal from 'decimal.js';

type DecimalInstance = InstanceType<typeof Decimal>;

export function validateX(value: string | null | undefined): DecimalInstance | null {
    if (value === null || value === undefined || value.trim() === "") return null;

    try {
        const x = new Decimal(value);
        if (x.lessThan(-3) || x.greaterThan(3)) return null;
        return x;
    } catch {
        return null;
    }
}

export function validateY(value: string | null | undefined): DecimalInstance | null {
    if (value === null || value === undefined || value.trim() === "") return null;

    try {
        const y = new Decimal(value);
        if (y.lessThan(-5) || y.greaterThan(5)) return null;
        return y;
    } catch {
        return null;
    }
}

export function validateR(value: string | null | undefined): DecimalInstance {
    if (value === null || value === undefined || value.trim() === "") return new Decimal(3);

    try {
        const r = new Decimal(value);
        if (r.lessThan(1)) return new Decimal(3);
        if (r.greaterThan(3)) return new Decimal(3);
        return r;
    } catch {
        return new Decimal(3);
    }
}
