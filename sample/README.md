Coverage samples
================

### Cobertura (Tested Compliant to java 8 at coveralls plugin 4.5.0)

note: We have flagged deprecated as it will not run with java 11 and minimum coveralls is java 11 past 4.5.0.

```
mvn -Pcobertura clean cobertura:cobertura
```


### JaCoCo (Tested Compliant to java 25)

```
mvn -Pjacoco clean verify jacoco:report
```

### Saga with Jasmine (Tested Compliant to java 25)

Run from the sample directory. Only module1 contains JavaScript specs.
The custom runner supports the older HtmlUnit browser embedded in Saga.

```
mvn -Psaga -pl module1 clean test saga:coverage
```

Expect two passing specs in `module1/target/jasmine/TEST-jasmine.xml`.
Check `module1/target/saga-coverage/total-coverage.xml` for hits in both
the `Localization` constructor and its `byKey` method.

### Clover (Tested Compliant to java 25)

```
mvn -Pclover clean test clover:aggregate clover:clover
```
