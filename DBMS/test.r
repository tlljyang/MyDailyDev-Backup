# 读取数据
data <- read.csv("RetirementFunds.csv")

# 查看数据结构确认列名
head(data)

# 创建柱状图
barplot(table(data$Star.Rating), 
        main = "Star Rating Distribution - Bar Chart",
        xlab = "Star Rating", 
        ylab = "Frequency",
        col = "steelblue")

# 创建带百分比的饼图
star_counts <- table(data$Star.Rating)
percentages <- round(100 * star_counts / sum(star_counts), 1)
labels <- paste(names(star_counts), "\n", percentages, "%", sep = "")

pie(star_counts, 
    labels = labels,
    main = "Star Rating Distribution - Pie Chart",
    col = rainbow(length(star_counts)))