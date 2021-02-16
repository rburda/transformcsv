#!/bin/bash

echo "Order Number,Year,Month,Day,Product Number,Count" >| file.csv

for number in {1..1000000}
do
  echo "1234,2021,03,01,67890,\"5,250.50\"" >> file.csv
done

exit 0
