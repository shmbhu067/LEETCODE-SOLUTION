
class Solution(object):
    def toggleLightBulbs(self, bulbs):
        status = [False] * 101

        for num in bulbs:
            status[num] = not status[num]

        ans = []

        for i in range(1, 101):
            if status[i]:
                ans.append(i)

        return ans
