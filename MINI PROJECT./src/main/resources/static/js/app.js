function openTaskForm() {

    document.getElementById("taskModal")
        .classList.add("show");

}

function closeTaskForm() {

    document.getElementById("taskModal")
        .classList.remove("show");

}


// SEARCH TASKS

document.addEventListener("DOMContentLoaded", function() {

    const searchInput =
        document.getElementById("searchInput");

    searchInput.addEventListener("input", function() {

        const searchValue =
            searchInput.value.toLowerCase();

        document.querySelectorAll(".task-card")
            .forEach(function(card) {

                const title =
                    card.querySelector("h3")
                        .textContent.toLowerCase();

                card.style.display =
                    title.includes(searchValue)
                        ? "flex"
                        : "none";

            });

    });

});