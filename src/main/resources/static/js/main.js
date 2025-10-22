document.addEventListener('DOMContentLoaded', async () => {

    const BASE_URL = 'http://localhost:8081/v1';
    const MIN_ROWS = 12;

    const DOM = {
        header: document.getElementById('header'),
        filterText: document.getElementById('filterText'),
        infoBtn: document.getElementById('infoBtn'),
        allBtn: document.getElementById('allBtn'),
        newestBtn: document.getElementById('newestBtn'),
        lotteryBtn: document.getElementById('lotteryBtn'),
        chngFiltersBtn: document.getElementById('chngFiltersBtn'),
        activityGridBody: document.getElementById('activityGridBody'),

        howManyRadioBtn: document.getElementById('howManyRadioBtn'),
        whatKindRadioBtn: document.getElementById('whatKindRadioBtn'),
        whereRadioBtn: document.getElementById('whereRadioBtn'),
        seasonRadioBtn: document.getElementById('seasonRadioBtn'),

        notificationModal: document.getElementById('notification'),
        notificationCloseBtn: document.getElementById('notificationCloseBtn'),
        notification1Modal: document.getElementById('notification1'), // Added for consistency
        notification1Text: document.getElementById('notification1Text'),
        notification1CloseBtn: document.getElementById('notification1CloseBtn'),
    };

    let currentActivities = [];

    const filterMapping = {
        howMany: { '1': 'onePerson', '2': 'twoPeople', 'Więcej': 'morePeople' },
        whatKind: { 'Artystyczne': 'art', 'Edukacyjne': 'educational', 'Ruchowe': 'motion' },
        where: { 'Na zewnątrz': 'outdoor', 'Wewnątrz': 'indoor', 'Do auta': 'inCar' },
        season: { 'Lato': 'summer', 'Zima': 'winter' }
    };

    const apiService = {
        async fetchActivities(filters = []) {
            let url = `${BASE_URL}/activities/filtered`;
            if (filters.length > 0) {
                const params = new URLSearchParams();
                filters.forEach(filter => params.append('filters', filter));
                url += `?${params.toString()}`;
            }
            try {
                const response = await fetch(url);
                if (!response.ok) {
                    throw new Error(`HTTP error! status: ${response.status}`);
                }
                return await response.json();
            } catch (error) {
                console.error('Error fetching activities:', error);
                showNotification(DOM.notification1Modal, DOM.notification1Text, 'Wystąpił błąd podczas ładowania aktywności.');
                return [];
            }
        },

        async fetchNewestActivities() {
            try {
                const response = await fetch(`${BASE_URL}/newest`);
                if (!response.ok) {
                    throw new Error(`HTTP error! status: ${response.status}`);
                }
                return await response.json();
            } catch (error) {
                console.error('Error fetching newest activities:', error);
                showNotification(DOM.notification1Modal, DOM.notification1Text, 'Wystąpił błąd podczas ładowania najnowszych aktywności.');
                return [];
            }
        },

        async fetchRandomActivities() {
            try {
                const response = await fetch(`${BASE_URL}/random`);
                if (!response.ok) {
                    throw new Error(`HTTP error! status: ${response.status}`);
                }
                return await response.json();
            } catch (error) {
                console.error('Error fetching random activities:', error);
                showNotification(DOM.notification1Modal, DOM.notification1Text, 'Wystąpił błąd podczas losowania aktywności.');
                return [];
            }
        },

        async updateFiltersBackendCall() {
            try {
                await fetch(`${BASE_URL}/fil`, {
                    method: 'PUT',
                    headers: { 'Content-Type': 'application/json' },
                    body: JSON.stringify({})
                });
            } catch (error) {
                console.warn('Warning: Error calling updateFilters (backend may not handle empty body for PUT /fil):', error);
            }
        }
    };

    function collectActiveFilters() {
        const activeFilters = [];
        const howManySelected = document.querySelector('input[name="howMany"]:checked');
        if (howManySelected && filterMapping.howMany[howManySelected.value]) {
            activeFilters.push(filterMapping.howMany[howManySelected.value]);
        }
        const whatKindSelected = document.querySelector('input[name="whatKind"]:checked');
        if (whatKindSelected && filterMapping.whatKind[whatKindSelected.value]) {
            activeFilters.push(filterMapping.whatKind[whatKindSelected.value]);
        }
        const whereSelected = document.querySelector('input[name="where"]:checked');
        if (whereSelected && filterMapping.where[whereSelected.value]) {
            activeFilters.push(filterMapping.where[whereSelected.value]);
        }
        const seasonSelected = document.querySelector('input[name="season"]:checked');
        if (seasonSelected && filterMapping.season[seasonSelected.value]) {
            activeFilters.push(filterMapping.season[seasonSelected.value]);
        }
        return activeFilters;
    }

    function renderActivities(activities) {
        DOM.activityGridBody.innerHTML = '';

        if (activities.length === 0) {
            const row = DOM.activityGridBody.insertRow(0);
            const cell = row.insertCell();
            cell.colSpan = 4;
            cell.textContent = 'Brak dostępnych aktywności.';
            cell.style.textAlign = 'center';
        } else {
            activities.forEach(activity => {
                const row = DOM.activityGridBody.insertRow();
                row.id = `activity-${activity.id}`;
                row.innerHTML = `
                    <td>${activity.name}</td>
                    <td>${activity.minTime}</td>
                    <td>${activity.maxTime}</td>
                    <td><button class="description-button" data-activity-id="${activity.id}">OPIS</button></td>
                `;

                row.querySelector('.description-button').addEventListener('click', (event) => {
                    const activityId = event.target.dataset.activityId;
                    toggleDetailsVisibility(activityId, activity.description);
                });
            });
        }

        const currentRows = DOM.activityGridBody.rows.length;
        const rowsToFill = MIN_ROWS - currentRows;
        for (let i = 0; i < rowsToFill; i++) {
            const emptyRow = DOM.activityGridBody.insertRow();
            emptyRow.innerHTML = '<td>&nbsp;</td><td>&nbsp;</td><td>&nbsp;</td><td>&nbsp;</td>';
        }
    }

    function toggleDetailsVisibility(activityId, description) {
        const existingDetailsRow = document.querySelector(`#activity-${activityId} + .activity-details-row`);
        if (existingDetailsRow) {
            existingDetailsRow.remove();
        } else {
            const activityRow = document.getElementById(`activity-${activityId}`);
            if (activityRow) {
                const detailsRow = DOM.activityGridBody.insertRow(activityRow.rowIndex + 1);
                detailsRow.classList.add('activity-details-row');
                const detailsCell = detailsRow.insertCell();
                detailsCell.colSpan = 4;
                detailsCell.innerHTML = `<div class="activity-details">${description}</div>`;
            }
        }
    }

    function setControlsEnabled(enabled) {
        DOM.infoBtn.disabled = !enabled;
        DOM.allBtn.disabled = !enabled;
        DOM.newestBtn.disabled = !enabled;
        DOM.lotteryBtn.disabled = !enabled;

        [DOM.howManyRadioBtn, DOM.whatKindRadioBtn, DOM.whereRadioBtn, DOM.seasonRadioBtn].forEach(group => {
            if (group) {
                group.querySelectorAll('input').forEach(radio => radio.disabled = !enabled);
            }
        });

        DOM.chngFiltersBtn.disabled = !enabled || !isAnyRadioSelected();
    }

    function resetRadioButtons() {
        document.querySelectorAll('input[name="howMany"]').forEach(radio => radio.checked = false);
        document.querySelectorAll('input[name="whatKind"]').forEach(radio => radio.checked = false);
        document.querySelectorAll('input[name="where"]').forEach(radio => radio.checked = false);
        document.querySelectorAll('input[name="season"]').forEach(radio => radio.checked = false);
    }

    function isAnyRadioSelected() {
        return document.querySelector('input[name="howMany"]:checked') ||
            document.querySelector('input[name="whatKind"]:checked') ||
            document.querySelector('input[name="where"]:checked') ||
            document.querySelector('input[name="season"]:checked');
    }

    function showNotification(modal, textElement = null, text = '') {
        if (textElement) {
            textElement.textContent = text;
        }
        modal.style.display = 'flex';
        setControlsEnabled(false);
    }

    function hideNotification(modal) {
        modal.style.display = 'none';
        setControlsEnabled(true);
        if (modal === DOM.notification1Modal) {
        }
    }

    async function handleActivityFetchButton(fetchFunction) {
        await apiService.updateFiltersBackendCall();
        resetRadioButtons();
        DOM.chngFiltersBtn.disabled = true;
        setControlsEnabled(false);

        currentActivities = await fetchFunction();
        renderActivities(currentActivities);
        setControlsEnabled(true);
    }

    const setupRadioGroupListener = (groupName) => {
        document.getElementById(`${groupName}RadioBtn`).addEventListener('change', async (event) => {
            if (event.target.type === 'radio') {
                await apiService.updateFiltersBackendCall();
                setControlsEnabled(false);

                const activeFilters = collectActiveFilters();
                currentActivities = await apiService.fetchActivities(activeFilters);
                renderActivities(currentActivities);
                DOM.chngFiltersBtn.disabled = false;

                setControlsEnabled(true);
            }
        });
    };

    DOM.filterText.addEventListener('input', async () => {
        await apiService.updateFiltersBackendCall();
        setControlsEnabled(false);

        const filterValue = DOM.filterText.value.toLowerCase();
        const filteredActivities = currentActivities.filter(activity =>
            activity.name.toLowerCase().includes(filterValue)
        );
        renderActivities(filteredActivities);
        resetRadioButtons();
        DOM.chngFiltersBtn.disabled = true;

        setControlsEnabled(true);
    });

    DOM.infoBtn.addEventListener('click', async () => {
        await apiService.updateFiltersBackendCall();
        showNotification(DOM.notificationModal);
    });
    DOM.notificationCloseBtn.addEventListener('click', () => hideNotification(DOM.notificationModal));
    DOM.notification1CloseBtn.addEventListener('click', () => hideNotification(DOM.notification1Modal));

    DOM.allBtn.addEventListener('click', () => handleActivityFetchButton(() => apiService.fetchActivities([])));
    DOM.newestBtn.addEventListener('click', () => handleActivityFetchButton(apiService.fetchNewestActivities));
    DOM.lotteryBtn.addEventListener('click', () => handleActivityFetchButton(apiService.fetchRandomActivities));

    DOM.chngFiltersBtn.addEventListener('click', async () => {
        await apiService.updateFiltersBackendCall();
        resetRadioButtons();
        setControlsEnabled(false);

        currentActivities = await apiService.fetchActivities();
        renderActivities(currentActivities);
        DOM.chngFiltersBtn.disabled = true;
        setControlsEnabled(true);
    });

    setupRadioGroupListener('howMany', {
        '1': 'oneStat', '2': 'twoStat', 'Więcej': 'moreStat'
    });
    setupRadioGroupListener('whatKind', {
        'Artystyczne': 'artStat', 'Edukacyjne': 'eduStat', 'Ruchowe': 'motionStat'
    });
    setupRadioGroupListener('where', {
        'Na zewnątrz': 'outdoorStat', 'Wewnątrz': 'indoorStat', 'Do auta': 'carStat'
    });
    setupRadioGroupListener('season', {
        'Lato': 'summerStat', 'Zima': 'winterStat'
    });

    async function initializeApp() {
        setControlsEnabled(false);
        await apiService.updateFiltersBackendCall();
        currentActivities = await apiService.fetchActivities();
        renderActivities(currentActivities);
        DOM.chngFiltersBtn.disabled = true;
        setControlsEnabled(true);
    }

    await initializeApp();
});
