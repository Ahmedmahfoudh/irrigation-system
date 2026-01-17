# Multi-stage build for Angular Frontend
FROM node:18-alpine AS build

WORKDIR /app

# Copy package files
COPY package*.json ./

# Install dependencies
RUN npm ci

# Copy source code
COPY . .

# Build for production
RUN npm run build

# Production stage with Nginx
FROM nginx:stable-alpine

# Copy custom nginx configuration
COPY nginx.conf /etc/nginx/conf.d/default.conf

# Copy built app from build stage
# Note: In Angular 17, the output might be in dist/irrigation-ui/browser
RUN rm -rf /usr/share/nginx/html/*
COPY --from=build /app/dist/irrigation-ui /usr/share/nginx/html
RUN if [ -d "/usr/share/nginx/html/browser" ]; then mv /usr/share/nginx/html/browser/* /usr/share/nginx/html/ && rm -rf /usr/share/nginx/html/browser; fi

# Expose port 80
EXPOSE 80

# Start nginx
CMD ["nginx", "-g", "daemon off;"]
