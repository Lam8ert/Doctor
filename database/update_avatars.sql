-- Update AI doctors' avatars (using DiceBear API - no special chars needed)
UPDATE ai_doctors SET avatar = 'https://api.dicebear.com/7.x/avataaars/svg?seed=doctor-zhao' WHERE id = 1;
UPDATE ai_doctors SET avatar = 'https://api.dicebear.com/7.x/avataaars/svg?seed=doctor-sun' WHERE id = 2;
UPDATE ai_doctors SET avatar = 'https://api.dicebear.com/7.x/avataaars/svg?seed=doctor-zhou' WHERE id = 3;
