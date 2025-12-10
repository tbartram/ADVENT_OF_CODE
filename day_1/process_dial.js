// This script processes input2.txt and counts how many times the dial lands on 0 after each instruction.
// Output is written to output.txt in the same directory.

const fs = require('fs');
const path = require('path');

const inputPath = path.join(__dirname, 'input2.txt');
const outputPath = path.join(__dirname, 'output.txt');

let dial = 50;
let count = 0;

const lines = fs.readFileSync(inputPath, 'utf-8').split(/\r?\n/);

for (const line of lines) {
    if (!line.trim()) continue;
    const match = line.match(/^([LR])(\d+)$/i);
    if (!match) continue;
    const dir = match[1].toUpperCase();
    const amount = parseInt(match[2], 10);
    if (dir === 'L') {
        dial = (dial - amount + 100) % 100;
    } else if (dir === 'R') {
        dial = (dial + amount) % 100;
    }
    if (dial === 0) count++;
}

fs.writeFileSync(outputPath, count + '\n');
console.log(`Result written to ${outputPath}`);