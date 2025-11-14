data <- read.csv("G:/R/RetirementFunds.csv")
avg_risk <- data$X5YrReturn[data$Risk == "Average"]
high_risk <- data$X5YrReturn[data$Risk == "High"]
par(mfrow = c(1, 2))
hist(avg_risk, breaks = 10, 
     xlab = "5-Year Return (%)", 
     ylab = "Frequency", 
     main = "Average Risk")
hist(high_risk, breaks = 10, 
     xlab = "5-Year Return (%)", 
     ylab = "Frequency", 
     main = "High Risk")
par(mfrow = c(1, 1))