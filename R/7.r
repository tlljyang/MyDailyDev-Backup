data <- read.csv("GulfProp2.csv")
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
cat("Interpretation: We are 95% confident that the true population mean number of days to sell for No Gulf View condominiums is between this.\n")
