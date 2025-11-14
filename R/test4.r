funds <- read.csv("G:/R/RetirementFunds.csv")
funds$Return <- cut(funds$X10YrReturn, 
                         breaks = c(0, 5, 10, 15, 20, Inf),
                         labels = c("0-5%", "5-10%", "10-15%", "15-20%", "20%+"),
                         right = FALSE, 
                         include.lowest = TRUE)
table <- table(funds$Return)
df <- as.data.frame(freq_table)
names(df) <- c("ReturnGroup", "Frequency")
df <-df[order(-df$Frequency), ]
df$Cumulative <- cumsum(df$Frequency)
df$CumulativePercentage <- df$Cumulative / sum(df$Frequency) * 100
df$Return <- factor(df$Return, levels = df$Return)
library(qcc)
return_counts <- df$Frequency
names(return_counts) <- df$Return
pareto.chart(return_counts,
             ylab = "Frequency",
             xlab = "10-Year Return Groups",
             main = "Pareto Chart for 10YrReturn Data",
             col = heat.colors(length(return_counts)))