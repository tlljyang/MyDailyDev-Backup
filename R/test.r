data <- read.csv("G:/R/RetirementFunds.csv", header = TRUE)
colnames(data)
star_rating <- data$Star.Rating
freq <- table(star_rating)
print(f)
par(mfrow = c(1, 2))
barplot(freq, 
        xlab = "Star Rating", 
        ylab = "Frequency", 
        col = "blue", 
        )
percentages <- round(100 * freq / sum(freq), 1)
labels <- paste(names(freq), "\n", percentages, "%", sep = "")
pie(freq, labels = labels)
par(mfrow = c(1, 1))

