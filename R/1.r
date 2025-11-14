n1 <- 100
l1 <- -1
h1 <- 1
p1 <- pnorm(h1) - pnorm(l1)
cat("(1).",p1*100, "%\n")
n2 <- 100
l2 <- -2
h2 <- 2
p2 <- pnorm(h2) - pnorm(l2)
cat("(2).",p2*100, "%\n")