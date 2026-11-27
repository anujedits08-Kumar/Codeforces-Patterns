ls = [int(a) for a in input().split()]
n,q = ls[0],ls[1]
lst1 = [int(i) for i in input().split()]
lst1.sort(key=None, reverse=True)

lst3 = [0]
total = 0
for l in lst1:
    total+=l
    lst3.append(total)

#print(lst3)

for j in range(q):
    lst2 = [int(k) for k in input().split()]
    x,y = lst2[0],lst2[1]
    
    print(lst3[x]-lst3[x-y])


# Problem: 1697B - Promo
# Link: https://codeforces.com/problemset/problem/1697/B
# Pattern: Sorting + Prefix Sums
# Time: O(N log N + Q) | Space: O(N)