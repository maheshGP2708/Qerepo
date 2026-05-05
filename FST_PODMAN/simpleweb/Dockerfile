# Specify Base Image
FROM docker.io/node:18-alpine 

# Work Directory
WORKDIR /usr/app

#copy the packjons.json 
copy package.json ./

# Install Dependencies
RUN npm install

#copy the rest of the application code
copy ./ ./

# Startup Command
CMD ["npm", "start"]