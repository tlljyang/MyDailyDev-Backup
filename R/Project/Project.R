install.packages('tinytex')
tinytex::install_tinytex()
data <- read.csv("/Users/tlljyang/dev/DailyDev/mydailydev/R/Project/Datasourse.csv")
model1 <- lm(totalPrice ~ ladderRatio, data = data)
summary_model1 <- summary(model1)
model2 <- lm(unitPrice ~ ladderRatio, data = data)
summary_model2 <- summary(model2)
cat("模型1的估计回归方程：\n")
cat("totalPrice =", round(coef(model1)[1], 4), "+", round(coef(model1)[2], 4), "* ladderRatio\n\n")

cat("模型2的估计回归方程：\n")
cat("unitPrice =", round(coef(model2)[1], 4), "+", round(coef(model2)[2], 4), "* ladderRatio\n\n")

# 假设检验
cat("模型1的假设检验结果：\n")
cat("H0: β1 = 0 (ladderRatio对totalPrice无显著影响)\n")
cat("H1: β1 ≠ 0 (ladderRatio对totalPrice有显著影响)\n")
cat("x5系数的p值 =", format(summary_model1$coefficients[2, 4], digits = 6), "\n")

if (summary_model1$coefficients[2, 4] < 0.05) {
  cat("在5%显著性水平下，拒绝零假设，ladderRatio对totalPrice有显著影响。\n\n")
} else {
  cat("在5%显著性水平下，不拒绝零假设，ladderRatio对totalPrice无显著影响。\n\n")
}

cat("模型2的假设检验结果：\n")
cat("H0: β2 = 0 (ladderRatio对unitPrice无显著影响)\n")
cat("H1: β2 ≠ 0 (ladderRatio对unitPrice有显著影响)\n")
cat("x5系数的p值 =", format(summary_model2$coefficients[2, 4], digits = 6), "\n")

if (summary_model2$coefficients[2, 4] < 0.05) {
  cat("在5%显著性水平下，拒绝零假设，ladderRatio对unitPrice有显著影响。\n\n")
} else {
  cat("在5%显著性水平下，不拒绝零假设，ladderRatio对unitPrice无显著影响。\n\n")
}

# 计算相关系数以确定更好的模型
cor1 <- cor(data$ladderRatio, data$totalPrice)
cor2 <- cor(data$ladderRatio, data$unitPrice)

cat("模型1（totalPrice ~ ladderRatio）的相关系数：", round(cor1, 4), "\n")
cat("模型2（unitPrice ~ ladderRatio）的相关系数：", round(cor2, 4), "\n")

# 确定更好的模型（绝对值更高的相关系数）
abs_cor1 <- abs(cor1)
abs_cor2 <- abs(cor2)

if (abs_cor1 > abs_cor2) {
  better_model <- model1
  better_response <- "totalPrice"
  better_cor <- cor1
  cat("\n选择模型1作为更好的模型（相关系数绝对值更高）。\n")
} else {
  better_model <- model2
  better_response <- "unitPrice"
  better_cor <- cor2
  cat("\n选择模型2作为更好的模型（相关系数绝对值更高）。\n")
}

# 在x5 = 0.5处计算95%预测区间
new_point <- data.frame(ladderRatio = 0.5)

# 均值响应的95%置信区间
ci_mean <- predict(better_model, newdata = new_point, 
                  interval = "confidence", level = 0.95)

# 个体响应的95%预测区间
pi_individual <- predict(better_model, newdata = new_point, 
                         interval = "prediction", level = 0.95)

cat("\n在ladderRatio = 0.5处的预测结果（基于更好的模型）：\n")
cat("点预测值：", round(ci_mean[1], 4), "\n\n")

cat("均值响应的95%置信区间：\n")
cat("下限：", round(ci_mean[2], 4), "上限：", round(ci_mean[3], 4), "\n\n")

cat("个体响应的95%预测区间：\n")
cat("下限：", round(pi_individual[2], 4), "上限：", round(pi_individual[3], 4), "\n\n")

cat("相关系数：", round(better_cor, 4), "\n")

# 可选：绘制散点图和回归线
# 绘制模型1的图形
plot(data$ladderRatio, data$totalPrice, 
     xlab = "Ladder Ratio", ylab = "Total Price",
     main = "模型1: TotalPrice ~ LadderRatio")
abline(model1, col = "red")

# 绘制模型2的图形
plot(data$ladderRatio, data$unitPrice, 
     xlab = "Ladder Ratio", ylab = "Unit Price",
     main = "模型2: UnitPrice ~ LadderRatio")
abline(model2, col = "blue")