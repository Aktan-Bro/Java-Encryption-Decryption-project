#!/bin/bash
javac Main.java || exit 1
pass=0
fail=0
for f in tests/input_*.txt; do
n=${f#tests/input_}
n=${n%.txt}
java Main < "$f" > actual_$n.txt
if diff -q --strip-trailing-cr actual_$n.txt tests/output_$n.txt > /dev/null; then
echo "PASS test $n"
pass=$((pass+1))
else
echo "FAIL test $n"
fail=$((fail+1))
fi
rm actual_$n.txt
done
echo "Passed: $pass  Failed: $fail"
