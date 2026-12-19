package in.main.service

import spock.lang.Specification

class Test extends Specification {

    def "should add two numbers"() {

        given:
        def calculator = new GroovyService()

        when:
        def result = calculator.add(90, 50)

        then:
        result == 140
    }
     def "should minus two numbers"() {

        given:
        def done = new GroovyService()

        when:
        def result = done.minus(90, 50)

        then:
        result == 20
    }
    
}