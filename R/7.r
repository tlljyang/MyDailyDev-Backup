cat("1.\n")
data <- read.csv("./R/GulfProp2.csv")
price <- t.test(data$GV.Sale.Price, conf.level = 0.95)$conf.int
cat("95% Confidence Interval for Population Mean Sales Price:\n")
cat("Lower:", round(price[1], 2), "Upper:", round(price[2], 2), "\n")
cat("95% confident that the true population mean sales price for Gulf View condominiums is between this.\n")
days<- t.test(data$GV.Days.to.Sell, conf.level = 0.95)$conf.int
cat("95% Confidence Interval for Population Mean Days to Sell:\n")
cat("Lower:", round(days[1], 2), "Upper:", round(days[2], 2), "\n")
cat("95% confident that the true population mean number of days to sell for Gulf View condominiums is between this.\n")
n_price <- t.test(data$NGV.Sale.Price, conf.level = 0.95)$conf.int
cat("95% Confidence Interval for Population Mean Sales Price:\n")
cat("Lower:", round(n_price[1], 2), "Upper:", round(n_price[2], 2), "\n")
cat("95% confident that the true population mean sales price for No Gulf View condominiums is between this.\n")
n_days <- t.test(data$NGV.Days.to.Sell, conf.level = 0.95)$conf.int
cat("95% Confidence Interval for Population Mean Days to Sell:\n")
cat("Lower:", round(n_days[1], 2), "Upper:", round(n_days[2], 2), "\n")
cat("95% confident that the true population mean number of days to sell for No Gulf View condominiums is between this.\n")

cat("2.\n")
n <- 170 + 166 + 82 
p1 <- 170/n
se1 <- sqrt(p1*(1-p1)/n)
lower1 <- p1 - 1.96*se1
upper1 <- p1 + 1.96*se1
p2 <- 166/n
se2 <- sqrt(p2*(1-p2)/n)
lower2 <- p2 - 1.96*se2
upper2 <- p2 + 1.96*se2
p3 <- 82/n
se3 <- sqrt(p3*(1-p3)/n)
lower3 <- p3 - 1.96*se3
upper3 <- p3 + 1.96*se3
cat("Each day: [", round(lower1, 2), ", ", round(upper1, 2), "]\n")
cat("Most days: [", round(lower2, 2), ", ", round(upper2, 2), "]\n")
cat("Sometimes or never: [", round(lower3, 2), ", ", round(upper3, 2), "]")