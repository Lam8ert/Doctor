const fs = require('fs');
const sql = fs.readFileSync(process.argv[2] || __dirname + '/diabetes_care_schema.sql', 'utf8');

// Find and replace the INSERT line
const lines = sql.split('\n');
let found = false;
for (let i = 0; i < lines.length; i++) {
  if (lines[i].includes("INSERT INTO ai_doctors (name, title, specialty, introduction, personality, sort_order)")) {
    // Add 'avatar' to column list
    lines[i] = lines[i].replace(
      "(name, title, specialty, introduction, personality, sort_order)",
      "(name, title, specialty, introduction, personality, avatar, sort_order)"
    );
    found = true;
  }
  if (found && lines[i].trim().endsWith("'专业严谨、耐心细致', 1),")) {
    lines[i] = lines[i].replace(
      "'专业严谨、耐心细致', 1),",
      "'专业严谨、耐心细致',\n 'https://api.dicebear.com/7.x/avataaars/svg?seed=doctor-zhao', 1),"
    );
  }
  if (found && lines[i].trim().endsWith("'温和亲切、通俗易懂', 2),")) {
    lines[i] = lines[i].replace(
      "'温和亲切、通俗易懂', 2),",
      "'温和亲切、通俗易懂',\n 'https://api.dicebear.com/7.x/avataaars/svg?seed=doctor-sun', 2),"
    );
  }
  if (found && lines[i].trim().endsWith("'权威自信、直击要点', 3);")) {
    lines[i] = lines[i].replace(
      "'权威自信、直击要点', 3);",
      "'权威自信、直击要点',\n 'https://api.dicebear.com/7.x/avataaars/svg?seed=doctor-zhou', 3);"
    );
    break;
  }
}

fs.writeFileSync(process.argv[2] || __dirname + '/diabetes_care_schema.sql', lines.join('\n'), 'utf8');
console.log('✅ SQL schema updated with doctor avatars!');
