# Write your MySQL query statement below
SELECT user.name, SUM(t.amount) AS balance
FROM Users user
JOIN Transactions t
ON user.account = t.account
GROUP BY user.account, user.name
HAVING SUM(t.amount) > 10000;