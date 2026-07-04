FROM node:18-alpine
WORKDIR /app
COPY package*.json ./
RUN npm ci
COPY . .
# On expose le port du CLI Angular et on force le host
EXPOSE 4200
CMD ["npm","start","--","--host","0.0.0.0","--poll","2000"]
