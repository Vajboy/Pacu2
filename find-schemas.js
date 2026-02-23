const fs = require('fs');
const path = require('path');

function findFiles(dir, filename, results = []) {
    const files = fs.readdirSync(dir);
    for (const file of files) {
        const fullPath = path.join(dir, file);
        if (fs.statSync(fullPath).isDirectory()) {
            if (file !== 'node_modules' && file !== '.git') {
                findFiles(fullPath, filename, results);
            }
        } else if (file === filename) {
            results.push(fullPath);
        }
    }
    return results;
}

const root = 'c:\\Users\\hp\\AndroidStudioProjects\\Pacu2';
console.log(`Searching for schema.prisma in ${root}...`);
const schemas = findFiles(root, 'schema.prisma');

for (const schema of schemas) {
    console.log(`\n--- ${schema} ---`);
    const content = fs.readFileSync(schema, 'utf8');
    const lines = content.split('\n').slice(0, 15);
    console.log(lines.join('\n'));
}
