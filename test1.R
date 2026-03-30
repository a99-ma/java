x <- v(c(1,4:5))



v <- c(1.2,2.3,4.2,8.5,6.3)

v[2:4]

b <- c(T,T,F,F,T)


v[b]


b <- c(T,F)

v[b]

d <- c(T,F,F,F,T,T)

v[d]


v((z>2))
v[(z<1 | z>3.5)]



y <- c("M","F","F","M","F")
y


yf <- factor(y)
yf






ecart <- function (a, b, epsilon = 0.1){
  d <- abs(a-b)
  res <- ifelse(d < epsilon,0,d)
  return(res)
}

ecart(a=12.2,b=11.9,epsilon = 1)
ecart(a=12.2,b=11.9)


extreme <- function(a,b){
  if(a<b){
    return (list(mini=a,maxi=b))
  }else
  {
    return (list(mini=b,maxi=a))
  }
}

z <- extreme(10,12)

print(z$mini)
print(z$maxi)
plage <- z$maxi - z$mini
print(plage)



v <- c("Ahmed", "Amine","Salma","Brahim","Amina")
v[1:3]

v[-1]


library(dblyr)
library(gglot2)

#machine learning
library(caret)
library(class)

#data 
library(caTools)
library(scales)

titanic <-  read.csv("../data/train.csv", no.string)

head(titanic)
view(titanic)

#data dimensions
dim(titanic)

#Column name
colunams(titanic)

str(titanic)


titanic$Survived = factor(Titanic$Survived)
titanic$Pclass = factor(titanic$Pclass, order=TRUE , levels = c(3,2,1) )
str(titanic)

Summary(titanic)

table(titanic$Survived)

library(Amelia)
missmap(titanic , col =c("black", "grey")
        
titanic <- titanic %>%
  mutate(
    FamilySize = SidSp + Parch + 1,
    IsAlone = ifelse(Famila)
  )

