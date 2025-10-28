import axios from 'axios';

export default {

    createLeague(league) {
        return axios.post('/leagues/create', league)
    },

    getAllLeagues(){
        return axios.get('leagues/allLeagues')
    },

    getLeaguesByPlayer(userId){
        return axios.get(`/leagues/player/${userId}`)
    },

    getLeaguesByOwner(userId){
        return axios.get(`/leagues/owner/${userId}`)
    },

    getLeagueById(leagueId){
        return axios.get(`leagues/${leagueId}`)
    },

    getPlayersByLeague(leagueId){
        return axios.get(`leagues/players/${leagueId}`)
    },

    addPlayerToLeague(userId,leagueId){
        return axios.post(`leagues/${leagueId}/addPlayer/${userId}`)
    },
}