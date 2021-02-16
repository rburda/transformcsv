# CSVTransformer
Simple library to transform a csv file to match a specified configuration.

## Usage
### Pre-reqs
- Java 1.8+ installed and in path
- Maven 3.6.3+ installed and in path

### Build
- from root directory run `mvn install`

### Run
- `java -jar target/transform-1.0-jar-with-dependencies.jar -c <config> -i <input_csv> -o <output_csv>`
- use `java -jar target/transform-1.0-jar-with-dependencies.jar -h` for more info

- pre-packaged example:
```
java -jar target/transform-1.0-jar-with-dependencies.jar \
 -c ./src/test/resources/sampleConfig.json \
 -i ./src/test/resources/transform_happypath_input.csv \
 -o ~/tmp/transform_output_example.csv
```

### Configuration
Each run requires a configuration file which describes the transformations requested.
A sample configuration can be found [here](src/test/resources/sampleConfig.json)

Documentation of the file is below:
<pre>
{
  <b>columns</b>: [  //each column that you want output will need to have an entry in this array
    {
      <b>"name"</b>: [string], //the expected name of the column in the output
      <b>"formatter"</b>: {  //describes how the raw input should be formatted in the output
        <b>"type"</b>: "[number|date|noop]",
        <b>"inputPattern"</b>: "[date|number pattern]", //expect the input in this pattern
        <b>"outputPattern"</b>: "[date|number pattern]" //format the output with this pattern
      },
      <b>"components"</b>: //each output column can be made up of multiple components.
                                // A component can be a static value, or a value from the input csv ]
        {
          <b>"name"</b>: [name of column from input],  (if applicable)
          <b>"type"</b>: "[input|static]"
        }
      ]
    }
  ]
}
</pre>
NOTE: Documentation for format patterns are listed below:
- [Number](https://docs.oracle.com/javase/8/docs/api/java/text/DecimalFormat.html)
- [Date](https://docs.oracle.com/javase/8/docs/api/java/text/SimpleDateFormat.html)

## Architecture
![alt text](docs/Model.png)

## Assumptions
- Lowering memory usage is better than speed in converting output
- Ordering of input rows should be maintained in output
- names of input columns are case sensitive
- size of input will not exceed ~50MB (more than likely will work on larger files, but has not been tested)



## Future enhancements considered
- HTTP API accessible
- input source extensibility (DB, HTTP, FTP, etc...)
- config source extensibility (DB, HTTP, FTP, etc...)
- composite components; allowing multi-step transformations by creating components out of other components
- add additional supported output types (money, etc...)
- feedback indicating progress on large file conversions
- option to overwrite output file
- packaging as executable (not requiring build from source)
- allow multiple input files
- more thorough unit testing
  - Some classes such as Driver were tested manually
  - large file sizes were tested manually
  - interesting inputs (large numbers, etc...)