function pad(value: number): string {
  return String(value).padStart(2, '0');
}

export function currentPeriod(date = new Date()): string {
  return `${date.getFullYear()}-${pad(date.getMonth() + 1)}`;
}

export function currentDate(date = new Date()): string {
  return `${currentPeriod(date)}-${pad(date.getDate())}`;
}
