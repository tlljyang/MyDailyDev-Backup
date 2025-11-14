data <- read.csv("G:/R/RetirementFunds.csv")
par(mfrow = c(1, 2))
plot(data$X3YrReturn, data$X5YrReturn, 
     xlab = "3Yr", 
     ylab = "5Yr",
     main = "5Yr vs 3Yr")
abline(lm(data$X5YrReturn ~ data$X3YrReturn), col = "red")
plot(data$X1YrReturn, data$X5YrReturn, 
     xlab = "1Yr", 
     ylab = "5Yr",
     main = "5Yr vs 1Yr")
abline(lm(data$X5YrReturn ~ data$X1YrReturn), col = "red")
par(mfrow = c(1, 1))