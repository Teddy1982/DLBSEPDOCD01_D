# React
FROM node:20-alpine AS build

WORKDIR /app

RUN npm cache clean --force

COPY ../package*.json ./

RUN rm -rf node_modules /root/.npm && npm ci

COPY ../ .

RUN npm run build

# Nginx
FROM nginx:1.27-alpine

# Alte Default-Config entfernen
RUN rm -f /etc/nginx/conf.d/default.conf

# Eigene nginx-Konfiguration
COPY nginx/nginx.conf /etc/nginx/nginx.conf

# React Build ins nginx-Root
COPY --from=build /app/dist /usr/share/nginx/html

EXPOSE 80

# nginx im Vordergrund starten
CMD ["nginx", "-g", "daemon off;"]

