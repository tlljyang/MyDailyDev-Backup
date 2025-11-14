data <- read.csv("G:/R/RetirementFunds.csv")
head(data)
names(data)
crosstab <- table(data$Type, data$Risk)
print(crosstab)
addmargins(crosstab)
prop.table(crosstab, 1) * 100
prop.table(crosstab, 2) * 100
library(gmodels)
CrossTable(data$Type, data$Risk, 
           prop.chisq = FALSE, 
           prop.t = FALSE, 
           prop.r = TRUE, 
           prop.c = TRUE)