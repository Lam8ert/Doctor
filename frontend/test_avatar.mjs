import { generateAvatar } from './src/utils/avatar.js';

const url = generateAvatar('赵晓峰', 64);
console.log('URL:', url);
console.log('Length:', url.length);
