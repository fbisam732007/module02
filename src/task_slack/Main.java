package task_slack;

import task_slack.controller.SachController;
import task_slack.repository.SachRepository;
import task_slack.service.SachService;
import task_slack.view.SachView;

public class Main {
    public static void main(String[] args) {
        SachController controller = new SachController(new SachService(new SachRepository()), new SachView());
        controller.chay();
    }
}
