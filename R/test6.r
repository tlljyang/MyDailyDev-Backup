data <- read.csv("G:/R/RetirementFunds.csv")
C <- data[[3]]
print("Column C unique values:")
print(unique(C))
growth <- grepl("Growth",C)
p <- mean(growth)
print(paste("percentage of Growth funds:", round(p, 6)))
n <- 100
least60 <- 1 - pbinom(59, size = n, prob = p)
less50 <- pbinom(49, size = n, prob = p)
print(paste("probability of at least 60 Growth funds:", round(least60, 6)))
print(paste("probability of less than 50 Growth funds:", round(less50, 6)))