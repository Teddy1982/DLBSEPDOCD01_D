FROM node:20-alpine AS runtime

WORKDIR /usr/src/app

# Prod-Umgebung
ENV NODE_ENV=production

# Nur package-Dateien kopieren
COPY package*.json ./

RUN npm ci --omit=dev

COPY . .

# Port
EXPOSE 3000

CMD ["npm", "start"]
