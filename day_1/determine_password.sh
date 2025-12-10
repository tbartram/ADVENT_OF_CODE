#!/bin/bash

STARTING_POINT=50

while IFS= read -r line; do

    direction="${line:0:1}"
    clicks="${line:1}"

    echo "Direction: $direction, Clicks: $clicks"

done < input.txt