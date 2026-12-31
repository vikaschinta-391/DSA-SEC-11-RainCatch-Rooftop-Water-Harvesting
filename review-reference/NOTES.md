# M3 and M4 reference notes (AI-assisted diagnostic)
## M3: inclusive rainfall range totals
Baseline: walk from left through right and add every day. Efficient: prefix[0] = 0; prefix[i+1] = prefix[i] + daily[i]. Then the inclusive total is prefix[right+1] - prefix[left].
- Direct scan: O(nq) worst-case time, O(1) auxiliary space per query.
- Prefix sums: O(n+q) time and O(n) auxiliary space, excluding output.
- In the four example queries the direct scan visits fourteen values, while building the prefix reads eight values and querying reads eight prefixes. These are calculated access counts, not timing benchmarks.

## M4: trapped water
Baseline: for each segment, scan to find the highest barrier on each side. Add the smaller of those maxima minus the segment height. Efficient: advance the pointer with the smaller known maximum; the other boundary is at least that high, so this side's trapped amount is determined.
- Direct scan: O(n²) time and O(1) auxiliary space.
- Two pointers: O(n) time and O(1) auxiliary space.
- Both use long accumulation. Valid roof heights are nonnegative integers.

## Diagnostic output (Java 21, original main source unchanged)
```
M3 direct: [115, 178, 41, 0]
M3 prefix: [115, 178, 41, 0]
M4 case 1: baseline=59, two pointers=59
M4 case 2: baseline=3, two pointers=3
M4 case 3: baseline=0, two pointers=0
M4 case 4: baseline=9, two pointers=9
M4 case 5: baseline=0, two pointers=0
M4 case 6: baseline=4294967294, two pointers=4294967294
M3: 382,090 range comparisons passed; M4: 19,532 arrays passed
```

Tests exhaustively enumerate arrays of length zero through six over values 0 through 4, compare every valid inclusive rainfall range and the complete roof result, and include large-value cases. The examples above also use explicit expected outputs. These test results do not prove correctness on every possible input, but independently agree with the existing optimized methods on the tested domain.

This file and comparison code were generated with AI assistance. Students should independently verify and explain their own implementations and measurements and cite assistance where applicable.
