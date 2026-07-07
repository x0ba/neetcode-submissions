class Solution:
    def isAnagram(self, s: str, t: str) -> bool:
        if len(s) != len(t):
            return False
        
        smap = {}
        tmap = {}

        for c in s:
            smap[c] = 1 if c not in smap else smap.get(c) + 1

        for c in t:
            tmap[c] = 1 if c not in tmap else tmap.get(c) + 1

        return smap == tmap
        