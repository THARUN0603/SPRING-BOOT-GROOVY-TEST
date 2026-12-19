package in.main.service
import in.main.repo.TaskRepository
import in.main.entity.Task
import in.main.entity.TaskStatus
import in.main.entity.TaskPriority
import spock.lang.Specification

class TaskServiceSpec extends Specification {

    TaskRepository repository = Mock()

    TaskService service = new TaskService(repository)


    // TEST 1: CREATE TASK

    def "should create a new task successfully"() {

        given:
        def title = "Prepare project presentation"

        when:
        def result = service.createTask(
                title,
                null,
                TaskPriority.HIGH
        )

        then:
        1 * repository.save({
            it.title == title &&
            it.priority == TaskPriority.HIGH &&
            it.status == TaskStatus.TODO
        }) >> { it[0] }

        result.title == title
        result.status == TaskStatus.TODO
    }


    // TEST 2: EMPTY TITLE

    def "should reject an empty task title"() {

        when:
        service.createTask("", null, TaskPriority.LOW)

        then:
        thrown(IllegalArgumentException)

        0 * repository._
    }


    // TEST 3: VIEW ALL TASKS

    def "should return all available tasks"() {

        given:
        def tasks = [
            new Task(
                "Complete documentation",
                null,
                TaskPriority.HIGH,
                TaskStatus.TODO
            ),
            new Task(
                "Develop login page",
                null,
                TaskPriority.MEDIUM,
                TaskStatus.DONE
            )
        ]

        when:
        def result = service.getAllTasks()

        then:
        1 * repository.findAll() >> tasks

        result.size() == 2
    }


    // TEST 4: UPDATE STATUS

    def "should update task status successfully"() {

        given:
        def task = new Task(
            "Write test cases",
            null,
            TaskPriority.MEDIUM,
            TaskStatus.TODO
        )

        when:
        def result = service.updateStatus(
            10L,
            TaskStatus.IN_PROGRESS
        )

        then:
        1 * repository.findById(10L) >>
                Optional.of(task)

        1 * repository.save(task) >> task

        result.status == TaskStatus.IN_PROGRESS
    }


    // TEST 5: TASK NOT FOUND

    def "should throw exception when task does not exist"() {

        when:
        service.updateStatus(99L, TaskStatus.DONE)

        then:
        1 * repository.findById(99L) >>
                Optional.empty()

        thrown(IllegalArgumentException)
    }


    // TEST 6: DELETE TASK

    def "should delete an existing task"() {

        when:
        service.deleteTask(5L)

        then:
        1 * repository.existsById(5L) >> true

        1 * repository.deleteById(5L)
    }

}